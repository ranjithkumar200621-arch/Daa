# Computer Networks Lab Programs

Each folder contains standalone files you can download and run directly.

| Folder | How to Run |
|---|---|
| `Exp01-Networking-Commands` | Windows CMD commands (see README) |
| `Exp02-TCP-Messaging` | `javac Server.java Client.java` → `java Server` then `java Client` |
| `Exp03-UDP-Messaging` | `javac udpBaseServer.java udpBaseClient.java` → `java udpBaseServer` then `java udpBaseClient` |
| `Exp04-TCP-File-Transfer` | `javac Filesender.java Filereceiver.java` → `java Filesender` then `java Filereceiver` (uses `send.txt`) |
| `Exp05-RPC-Calculator` | `javac Server.java Client.java` → `java Server` then `java Client` |
| `Exp06-ARP-RARP` | `javac arp_rarp.java` → `java arp_rarp` |
| `Exp07-Web-Page-Download` | `javac Main.java` → `java Main` |
| `Exp08a-RS232C` | Requires `javax.comm` (`comm.jar`) and `COM1` (see README) |
| `Exp08b-Phone-Directory` | `javac PhoneDirectory.java PhoneBookServer.java PhoneBookClient.java` → `java PhoneBookServer Book.txt localhost 2300` then `java PhoneBookClient localhost 2300` |
| `Exp09-RMI` | `javac myinterface.java RMIServer.java RMIClient.java` → `rmiregistry` → `java RMIServer` → `java RMIClient` |
| `Exp10-Multicast-Chat` | `javac GroupChat.java` → `java GroupChat 239.0.0.1 1234` |
