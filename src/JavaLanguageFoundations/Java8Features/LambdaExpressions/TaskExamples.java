package JavaLanguageFoundations.Java8Features.LambdaExpressions;

public class TaskExamples {

    private final TaskExecutor executor = new TaskExecutor();

    public void demonstrateLambda() {

        // Lambda expression
        Task printTask = () -> System.out.println("Running task using lambda");

        executor.runTask(printTask);
    }
}
