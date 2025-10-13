$socket = New-Object System.Net.Sockets.TcpClient("localhost", 8080)
$stream = $socket.GetStream()
$writer = New-Object System.IO.StreamWriter($stream)
$reader = New-Object System.IO.StreamReader($stream)
$writer.AutoFlush = $true

Write-Host $reader.ReadLine()

$writer.WriteLine("receipts")

Write-Host $reader.ReadLine()

$socket.Close()
