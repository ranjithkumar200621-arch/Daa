# Exp 09 — RMI (Remote Method Invocation)

Run in three terminals inside this folder:

```bash
# Terminal 1: compile and start RMI registry
javac myinterface.java RMIServer.java RMIClient.java
rmiregistry

# Terminal 2: start server
java RMIServer

# Terminal 3: run client
java RMIClient
```
