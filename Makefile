.PHONY: build test run docker-build docker-run clean

build:
	./gradlew build

test:
	./gradlew test

run:
	./gradlew bootRun

docker-build:
	docker build -t spring-boot-kotlin-monolithic-boilerplate .

docker-run:
	docker-compose up --build

clean:
	./gradlew clean
