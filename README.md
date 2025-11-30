# Example using Web Push Notifications in Spring boot

This project is just an example of use of web push notifications in Spring boot using https://github.com/martijndwars/spring-boot-web-push

With this project you can:
* subscribe giving a name to client subscription and send notification to all client subscriptions.
* unsubscribe and send the notification to all other client subscriptions.
* send a notification to any client subscription.

## dependencies in this project

In this project we need this dependencies:

```
<dependency>
	<groupId>nl.martijndwars</groupId>
	<artifactId>web-push</artifactId>
	<version>5.1.1</version>
</dependency>
		
<dependency>
	<groupId>org.bouncycastle</groupId>
	<artifactId>bcprov-jdk18on</artifactId>
	<version>1.78.1</version>
</dependency>

<dependency>
	<groupId>org.bouncycastle</groupId>
	<artifactId>bcpkix-jdk18on</artifactId>
	<version>1.78.1</version>
</dependency>
```

## Prerequisites

You need a working environment with:
* [Git](https://git-scm.com) - You can install it from https://git-scm.com/downloads.

## Getting started

To test this project clone the project:

```
git clone https://github.com/tcrurav/spring-boot-push-notifications-using-vapid-keys.git
```

Install all dependencies:

```
cd frontend
npm install

cd backend
npm install
```

Run the following command in your backend to get a pair of public and private keys:

```
npx web-push generate-vapid-keys
```

Edit your application.properties in your spring boot backend:

```
vapid.public.key=<your-vapid-public-key>
vapid.private.key=<your-vapid-private-key>
```

Create a .env in your frontend folder with your own data:

```
VITE_API_URL=http://localhost:8080/api/subscriptions
VITE_PUBLIC_KEY=<your-vapid-public-key>
VITE_PUBLIC_URL=
```

Finally run both your backend and frontend.

To run your frontend:

```
cd frontend
npm run dev
```

To test this project the best is to open 3 diferent browsers and start sending notifications.

Enjoy!!!

## Built With

* [Visual Studio Code](https://code.visualstudio.com/) - The Editor used in this project.
* [webpush-java](https://github.com/web-push-libs/webpush-java) - A Web Push library for Java 8. Supports payloads and VAPID.

## Acknowledgments

* https://gist.github.com/PurpleBooth/109311bb0361f32d87a2. A very complete template for README.md files.
* https://www.conventionalcommits.org/en/v1.0.0/. A specification for adding human and machine readable meaning to commit messages.
* https://nvie.com/posts/a-successful-git-branching-model/. A successful Git branching model.
* https://learngitbranching.js.org/?locale=es_ES. A really funny game to learn Git branching.
* https://github.com/martijndwars/spring-boot-web-push. Spring Boot + Maven + Web Push.
* https://github.com/web-push-libs/webpush-java

