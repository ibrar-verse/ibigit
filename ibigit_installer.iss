[Setup]
AppName=Ibigit
AppVersion=1.0
DefaultDirName={autopf}\Ibigit
DefaultGroupName=Ibigit
OutputDir=installer_output
OutputBaseFilename=IbigitSetup
SetupIconFile=ibigit.ico
Compression=lzma
SolidCompression=yes
ChangesEnvironment=yes

[Files]
Source: "dist\ibigit\*"; DestDir: "{app}"; Flags: ignoreversion recursesubdirs createallsubdirs

[Icons]
Name: "{group}\Ibigit"; Filename: "{app}\ibigit.exe"
Name: "{autodesktop}\Ibigit"; Filename: "{app}\ibigit.exe"

[Registry]
Root: HKCU; Subkey: "Environment"; ValueType: expandsz; ValueName: "Path"; ValueData: "{olddata};{app}"; Check: NeedsAddPath(ExpandConstant('{app}'))

[Code]
function NeedsAddPath(Param: string): boolean;
var
  OrigPath: string;
begin
  if not RegQueryStringValue(HKEY_CURRENT_USER, 'Environment', 'Path', OrigPath) then
  begin
    Result := True;
    exit;
  end;
  Result := Pos(';' + UpperCase(Param) + ';', ';' + UpperCase(OrigPath) + ';') = 0;
end;