FROM node:22-bookworm-slim

RUN npm install --global firebase-tools@14.27.0

WORKDIR /app
COPY --chown=node:node firebase.json ./
RUN chown node:node /app
USER node

CMD ["firebase", "emulators:start", "--project", "demo-vetly", "--only", "auth"]
