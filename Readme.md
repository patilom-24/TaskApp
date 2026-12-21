# task manager

this is a simple task manager made with spring boot and mysql. you can add, see, edit, delete and complete tasks from a web page.

i made it to understand how a web page talks to a java backend and how data gets saved in a database.

## what it can do
- add a task with a title and description
- show all tasks in a table
- edit a task
- delete a task
- mark a task as completed
- show a message if the task is already completed

## tech stack
- java 17+
- spring boot (spring web, spring data jpa)
- mysql
- html, css and javascript
- maven

## how it works
1. i do something on the page, like clicking a button
2. javascript sends a request to the backend
3. the controller receives it
4. the service does the work
5. the repository talks to mysql
6. the result comes back and the page updates

## project parts
- `Task.java`: what a task has (id, title, discription, isCompleted)
- `TaskRepo.java`: database work, using `JpaRepository`
- `TaskService.java`: the main logic
- `TaskController.java`: the api urls
- `index.html`: the page

## backend methods

### controller (`TaskController.java`)
it receives the request from the page, calls the service and sends back a reply.

- `getAllTask()`: runs on `GET /tasks` and returns the list of tasks
- `addTask(task)`: runs on `POST /add`, saves a new task and returns it with status 201 (created)
- `updateTask(task)`: runs on `POST /update` and returns the changed task with status 200 (ok)
- `deleteTask(id)`: runs on `DELETE /delete/{id}` and returns status 204 (no content)
- `completeTask(id)`: runs on `POST /complete/{id}`. it returns `true` if the task is completed now, or status 400 with `false` if it was already completed

### service (`TaskService.java`)
this is where the logic is.

- `findAll()`: gets every task from the repository
- `addTask(task)`: saves a new task
- `update(task)`: saves a task that already has an id, so the old row gets changed
- `deleteTask(id)`: deletes the task with that id
- `markComplete(id)`: finds the task first. if it is already completed it returns `false`. if not, it sets it to completed, saves it and returns `true`. if the id is not found, it throws an error

### repository (`TaskRepo.java`)
it has no code of its own. it extends `JpaRepository`, so these methods come ready:

- `findAll()`: reads all rows
- `findById(id)`: finds one row
- `save(task)`: inserts a new row, or updates it if the id already exists
- `deleteById(id)`: removes a row

### annotations used
- `@RestController`: makes the class handle web requests
- `@Service`: marks the logic class
- `@Entity`: connects the `Task` class to a database table
- `@Id` and `@GeneratedValue`: the id is the primary key and is made by the database
- `@Column`: sets rules for a column, like title cannot be empty (null)
- `@GetMapping`, `@PostMapping`, `@DeleteMapping`: connect a url to a method
- `@RequestBody`: turns the json from the page into a `Task` object
- `@PathVariable`: takes the id from the url
- `@Autowired`: lets spring give the service object to the controller

## javascript functions
- `loadTasks()`: gets all tasks and shows them in the table
- `editTask(task)`: puts the task back in the form so i can change it
- `deleteTask(id)`: deletes one task
- `completeTask(id)`: marks one task as completed
- `resetForm()`: clears the form and goes back to add mode
- `makeButton(text, onClick)`: creates a button for each row
- `request(url, options)`: calls the backend and throws an error if it fails
- form `submit` event: adds a new task, or updates it if i am editing

## javascript methods used
- `fetch()`: sends a request to the backend
- `async` / `await`: waits for the reply before going ahead
- `JSON.stringify()`: turns an object into json text
- `json()`: turns the json reply back into an object
- `getElementById()`: finds an element on the page
- `addEventListener()`: runs code when something happens
- `preventDefault()`: stops the page from reloading on submit
- `createElement()`: makes a new element
- `map()`: makes one table row for each task
- `replaceChildren()`: replaces the old rows with new ones

## api
| method | url | work |
|---|---|---|
| GET | `/tasks` | get all tasks |
| POST | `/add` | add a task |
| POST | `/update` | update a task |
| DELETE | `/delete/{id}` | delete a task |
| POST | `/complete/{id}` | complete a task |

## how to run
1. install java, mysql and intellij idea
2. start mysql
3. add this in `application.properties`:

```properties
spring.application.name=app
spring.datasource.url=jdbc:mysql://localhost:3306/taskdb?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
```

4. set `DB_PASSWORD` in the environment variables of your run configuration
5. run `AppApplication`
6. open http://localhost:8080

## screenshots
taken while building the project.

![add task]![img.png](img.png)
![task list]![img_1.png](img_1.png)
![edit task]![img_2.png](img_2.png)
![task updated]![img_3.png](img_3.png)
![task deleted]![img_4.png](img_4.png)
![task completed]![img_5.png](img_5.png)
![img_6.png](img_6.png)

## MoreSS of Updared ui 
![img_7.png](img_7.png)
![img_8.png](img_8.png)
![img_9.png](img_9.png)
![img_10.png](img_10.png)
![img_11.png](img_11.png)
## author
om patil, [github.com/patilom-24](https://github.com/patilom-24)