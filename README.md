Atelier4 — Distributed EJB example
=================================

What I implemented
- A JPA entity `Person` (id, name, email).
- A remote EJB interface `PersonServiceRemote` and a stateless session bean `PersonServiceBean` that persists `Person` entities.
- The existing `HelloServlet` now injects the EJB with `@EJB` and shows a list of persons (creates sample data if empty).
- `persistence.xml` configured to use H2 in-memory DB for local tests.
- `pom.xml` updated to include H2 runtime dependency.

How to build

1. Package the WAR:

```powershell
.
# On Windows PowerShell
.\mvnw package
```

How to run

This project produces a WAR that must be deployed to a Jakarta EE application server that supports EJBs (for example WildFly, Payara, OpenLiberty, or TomEE).

1. Deploy `target/atelier4-1.0-SNAPSHOT.war` to your app server.
2. Access the application main page (index) or the servlet at `/atelier4/hello-servlet` depending on your server context path.

Notes and assumptions
- The `@EJB` injection works only when the app is deployed to a full Jakarta EE server that provides an EJB container. Running the WAR in a plain servlet container (Tomcat) without an EJB container will not inject the bean.
- For local unit/integration tests using the embedded H2 DB, the persistence unit is configured as `RESOURCE_LOCAL`. In a Jakarta EE server you may want to configure container-managed transactions and a container-provided datasource.

Next steps (optional)
- Add an integration test that boots an embeddable Jakarta EE server (or use Arquillian / Testcontainers) to verify the EJB and persistence behavior.
- Configure a datasource on the target app server and switch `persistence.xml` to use JTA if desired.
