$summary = "target\test-summary.txt"
if (Test-Path $summary) {
    Get-Content $summary | ForEach-Object { Write-Host $_ }
} else {
    Write-Host "No summary file found at '$summary'. Run 'mvn clean test' first to produce it." -ForegroundColor Yellow
}

