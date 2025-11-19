✔ After running the Spring Boot application, follow these essential steps to verify 
whether the Docker connection is working properly:

✅ Where to Run These Commands?
Command Type	                             Where to Run
docker build / docker run	                 System Terminal (cmd / PowerShell)
docker compose up --build	                 System Terminal (cmd / PowerShell)
docker ps, docker logs	                     System Terminal
Docker Desktop UI	Only for viewing containers, logs, images

📌 Steps You Should Follow:
1️⃣ Go to your project folder (where Dockerfile & docker-compose.yml exist)
cd C:\Users\YourName\Projects\SpringBootWithDocker   // Example path

2️⃣ Run Docker Compose (Recommended)
docker compose up --build

3️⃣ View Logs
docker compose logs -f product-service

4️⃣ Stop Containers
docker compose down

❓ What About Docker Desktop?
You do NOT type commands inside Docker Desktop.
Docker Desktop just shows running containers, images, logs — but commands must be typed in terminal.

✔ Best Practice (You Should Follow):
Use PowerShell or Git Bash (better than CMD).

Example:
docker build -t product-service:1.0 .
docker run -d --name product-service -p 8080:8080 --env SPRING_DATASOURCE_URL=jdbc:mysql://host.docker.internal:3306/microServiceDemo?serverTimezone=UTC  product-service:1.0

🧠 Bonus Tip – VS Code Terminal is BEST 🚀
If you're using VS Code → open terminal there and run all commands.


Once you run this command:

docker compose up --build

✔ What Should You Check Next?
🖥 1. In Terminal – Check Logs
docker compose logs -f

You should see:
MySQL container starting

Spring Boot application starting
Message like: Started ProductServiceApplication in 5.123 seconds

📌 2. In Docker Desktop – What to Look For?
What to Check	   What You Should See
Containers Tab	   Two containers running: mysql and product-service
Images Tab	       Your built image product-service:latest or custom tag
Logs	           Spring Boot logs visible when selecting product-service
Ports	           Product service should show 8080 exposed
🧾 Expected Containers (Docker Desktop → Containers)

Example:
CONTAINER NAME          STATUS       PORTS
product-service         Running      8080:8080
mysql                   Running      3306:3306

🔗 3. Test API in Browser / Postman
Open this in browser:
http://localhost:8182/api/products

Or use Postman:
GET → http://localhost:8182/api/products

If response is coming → Docker setup is successful!

🛑 4. Stop Containers (if needed)
docker compose down

💡 EXTRA TIP – To Check Health of DB
Inside terminal:

docker exec -it mysql bash
mysql -u root -p
SHOW DATABASES;

