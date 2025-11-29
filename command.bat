
ECHO OFF
REM //===========================================================================
REM //             سْــــــــــــــــــــــمِ اﷲِارَّحْمَنِ ارَّحِيم          		
REM //                                                                    
REM //===========================================================================
COLOR 1f

TITLE PROJE_YEDEKLENIYOR

SET EXC_DIR=%CD%
for %%I in (.) do set PROJ_NAME=%%~nxI
SET M=1
SET BUILD_PATH=C:\Temp\

echo %1

IF "%1" == "c" (
	"C:\Program Files\TortoiseSVN\bin\TortoiseProc.exe" /command:commit /logmsg:"calismalar %2" /path:"%CD%" /closeonend:2 /notempfile /noninteractive /quiet
	ECHO Islen tamamlandi
	ECHO. 
	CLS
	ECHO ON
	GOTO :EOF
)
IF "%1" == "u" (
	"C:\Program Files\TortoiseSVN\bin\TortoiseProc.exe" /command:update /path:"%CD%" /closeonend:2 /notempfile
	ECHO Islen tamamlandi
	ECHO. 
	CLS
	ECHO ON
	GOTO :EOF
)
IF "%1" == "r" (
	COPY %BUILD_PATH%android-release.apk "%UserProfile%\Google Drive\Projeler\ViM\"%2.apk /Y
	START EXPLORER "%UserProfile%\Google Drive\Projeler\ViM\"
	ECHO Islen tamamlandi
	ECHO. 
	CLS
	ECHO ON
	GOTO :EOF
)
IF "%1" == "gc" (
	git commit add . & git commit -m %~2
	ECHO Islen tamamlandi
	ECHO. 
	CLS
	ECHO ON
	GOTO :EOF
)

IF "%1" == "b" (
ECHO ON
IF NOT EXIST %EXC_DIR%\YEDEK\ (
	MD %EXC_DIR%\YEDEK\	
)

CD %EXC_DIR%\YEDEK\

:KONTROL
IF EXIST %PROJ_NAME%_%M%.rar GOTO ARTIR

rar a -r -x*\.svn\* -x*\node_modules\* -x*\platforms\* -x*\.git\* -x*\YEDEK\* -x*\.vscode\* -x*\www\* -ed -ep1 %PROJ_NAME%_%M%.rar %EXC_DIR%\

ECHO %date:~4,2%-%date:~7,2%-%date:~10,4% %time:~0,2%:%time:~3,2% %~2 %PROJ_NAME%_%M%.rar >>backup.log & GOTO :BITTI

)

IF "%1" == "" (
	COLOR 4f
	ECHO ...............PARAMETRE EKSIK.................
	ECHO .....c - Svn Commit............................
	ECHO  ....u - Svn Update............................
	ECHO  ....r - Release...............................
	ECHO  ....b - Backup................................
	ECHO. 
	ECHO ON
	GOTO :EOF
)

:BITTI
ECHO. 

ECHO Islem tamamlandi
CD ..
COLOR 0F
GOTO :EOF

:ARTIR
SET /a M=%M%+1
GOTO KONTROL
