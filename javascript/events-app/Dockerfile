# 1. Start from an official image that already has Node.js 24 installed
FROM node:24-alpine

# 2. Inside the container, work in the folder /app
WORKDIR /app

# 3. Copy only the package files first
COPY package*.json ./

# 4. Install the libraries (production only)
RUN npm ci --omit=dev

# 5. Copy the rest of your project
COPY . .

# 6. Tell Node this is production
ENV NODE_ENV=production

# 7. The app listens on port 3000
EXPOSE 3000

# 8. Don't run as the admin user (safer)
USER node

# 9. The command that starts the app
CMD ["node", "src/server.js"]