As a developer at GobbleMaps, you work on the navigation app's traffic estimation system. Users are often frustrated by unexpected traffic delays, prompting GobbleMaps to implement a solution with better estimates.

While a previous team has already built models providing estimates, your focus is on implementing an interface for it via an RPC. Your system will determine the traffic estimation strategy based on the distance between source and destination and provide a traffic estimate for a given route.

**Requirement:** Your implementation of the service must always work correctly, even if multiple requests are processed in parallel.

## Part 1: Proto
### Complete the proto file

**1.1:** Define the following types which you will need to define the RPC requests:
- A `Position` containing an `x`: `int32` and `y`: `int32`.
- A `RouteRequest` containing a `source`: `Position` and a `destination`: `Position` as well as a `date`: `string`.
- A `RouteSegement` containing an `id`: `int64`, `congestionLevel`: `float`, `distance`: `int32`, and an `estimatedDuration`: `int32`.
- A `TrafficResponse` containing a `date`: `string` and a `segments`: `List of RouteSegment`.

**1.2:** Then, define a RPC request named `getTrafficData` in the proto file for the service. It should take a `RouteRequest` as an argument and return a `TrafficResponse`.

**Hint:** You only get points for the definition of the RPC request `getTrafficData`, if it is also correctly defined in the `TrafficServiceImpl` class. (See task 3.1)

**Hint:** After you implement the proto file, perform a gradle build to ensure the classes corresponding to your proto file are built and can be found by your IDE.

## Part 2: Choose and implement the correct pattern for selecting a model

Your company has already developed two models to estimate traffic for a given date and route:
1. An expensive, but precise model
2. A cheap, but imprecise model

**Hint 1:** These models are **not** in the template, you should **only** implement the **correct pattern** as defined below. The models should return an empty optional when called.  
**Hint 2:** If you were **not** able to complete the **proto file**, you can use the `DummyResponse` and `DummyRequest` (Utils.java) for this exercise instead.

### Implement the pattern

**2.1:** Your task is to choose the correct pattern for selecting a traffic model from the pictures below and implement all the classes, methods, and fields.

**Hint:** Implement these classes in the package `org.gobblemaps.server.db`. The pattern should be able to handle all the mentioned requirements.
**Important:** Make sure to double-check class/function names for spelling mistakes.

<!--### Task 1.1: Implement a suitable pattern

Create two strategies, a `PreciseModelStrategy` and an `ImpreciseModelStrategy`.
Also, create an interface for the two strategies to inherit from.
You must choose between two design patterns (a) and (b) listed below to implement the logic for selecting the appropriate model.
Consider which pattern allows for better encapsulation and flexibility in selecting different traffic models at runtime. Only one of these patterns is suitable for this task.

-->

a)

![Singleton.png](./img/Markdown_2024-07-06T12-12-12-008_03c29660.png)


b)

![Strategy.png](./img/Markdown_2024-07-06T12-12-18-841_4f47cd48.png)


### Implement the model selection

**2.2:** Then, implement the method in the `Database` class which is responsible for selecting the model in the following way: (see **Hint 2** regarding dummies.)

**Hint:** For pattern a, the method is `createAndSetTrafficModel`. For pattern b, the method is `getTrafficModel`.  
**Note:** You only get points for this taks if you have choosen the correct pattern.

- Calculate the distance between the source and destination using the Pythagorean theorem:

$$ distance = \sqrt{(x1 - x2)^2 + (y1 - y2)^2} $$

- Then, use the `getTrafficEstimateByDate` function to get a general estimate for the traffic.
- Finally, if the returned "traffic estimate by date" multiplied by the calculated distance is smaller than 25, the method should select the precise (expensive) model; otherwise, the imprecise (cheap) model.

## Part 3: RPC

3.1 Now that you've finished implementing the traffic estimation logic, your next task is finishing the RPC implementation.

### Implement the Traffic Estimation Service

Implement `getTrafficData` RPC server handler:

- In the `TrafficServiceImpl` class, implement the `getTrafficData` RPC handler.
- Use the `Database` you implemented before to get the `TrafficResponse` for the given `RouteRequest` and return it to the caller.
- If the model is not able to estimate traffic (i.e., the optional is empty), return an error with the message `"No data available."`.

## Local Testing (Optional)

To test the implementation locally, you can uncomment the `NavigationClient` main method.  
Then, start the `TrafficServer` and the `NavigationClient`.

## Common Issues (Optional)


<details><summary> **My IDE cannot find the classes generated from the proto file** </summary>

After defining your proto file, make sure to re-build the project using gradle.
</details>
