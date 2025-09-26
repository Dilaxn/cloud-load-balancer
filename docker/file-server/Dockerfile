# Use the official Node.js image
FROM node:16

# Set the working directory
WORKDIR /usr/src/app

# Copy package.json and package-lock.json
COPY package.json package-lock.json ./

# Install dependencies
RUN npm install

# Copy the server script
COPY server.js .

# Expose the port the file server will run on
EXPOSE 3000

# Command to start the server
CMD ["node", "server.js"]
