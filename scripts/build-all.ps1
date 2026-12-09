param(
    [switch] $NoClean
)

$ErrorActionPreference = "Stop"
$Versions = @("fabric-1.21", "fabric-1.21.9", "fabric-1.21.11",
              "fabric-26.1", "fabric-26.2", "fabric-26.3", "fabric-26.4",
              "neoforge-1.21", "neoforge-1.21.9", "neoforge-1.21.11",
              "neoforge-26.1", "neoforge-26.2", "neoforge-26.3")

foreach ($Version in $Versions) {
    & (Join-Path $PSScriptRoot "build-version.ps1") $Version -NoClean:$NoClean
    if ($LASTEXITCODE -ne 0) {
        exit $LASTEXITCODE
    }
}
