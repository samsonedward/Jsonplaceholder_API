package Tests;


import core.ApiClient;
import core.ApiConstants;
import domain.Post;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import static io.restassured.RestAssured.given;


@Execution(ExecutionMode.CONCURRENT)

public class PostApiTest {

	@BeforeAll
	public static void configureRestAssured() {
		RestAssured.baseURI = ApiConstants.BASE_URL;
	}

	 @Test
	    public void testGetAllPosts() {
	        Response response = given()
	                .when()
	                .get(ApiConstants.POSTS_ENDPOINT)
	                .then()
	                .statusCode(200)
	                .extract().response();

	        Assertions.assertTrue(response.jsonPath().getList("$").size() > 0, "No posts found");
	    }

	    @Test
	    public void testGetPostById() {
	        int postId = 1;
	        Response response = given()
	                .when()
	                .get(ApiConstants.POSTS_ENDPOINT + "/" + postId)
	                .then()
	                .statusCode(200)
	                .extract().response();

	        Assertions.assertEquals(postId, response.jsonPath().getInt("id"), "Post ID does not match");
	    }

	    @Test
	    public void testGetPostComments() {
	        int postId = 1;
	        Response response = given()
	                .when()
	                .get(ApiConstants.POSTS_ENDPOINT + "/" + postId + "/comments")
	                .then()
	                .statusCode(200)
	                .extract().response();

	        Assertions.assertTrue(response.jsonPath().getList("$").size() > 0, "No comments found for the post");
	    }

	    @Test
	    public void testPostCreation() {
	        Post newPost = new Post();
	        newPost.setUserId(1);
	        newPost.setTitle("New Post Title");
	        newPost.setBody("This is the body of the new post");

	        Response response = given()
	                .contentType(ContentType.JSON)
	                .body(newPost)
	                .when()
	                .post(ApiConstants.POSTS_ENDPOINT)
	                .then()
	                .statusCode(201)
	                .extract().response();

	        Assertions.assertEquals(newPost.getTitle(), response.jsonPath().getString("title"), "Post title does not match");
	    }

	    @Test
	    public void testPutUpdatePost() {
	        int postId = 1;
	        Post updatedPost = new Post();
	        updatedPost.setUserId(1);
	        updatedPost.setId(postId);
	        updatedPost.setTitle("Updated Title");
	        updatedPost.setBody("Updated body of the post");

	        Response response = given()
	                .contentType(ContentType.JSON)
	                .body(updatedPost)
	                .when()
	                .put(ApiConstants.POSTS_ENDPOINT + "/" + postId)
	                .then()
	                .statusCode(200)
	                .extract().response();

	        Assertions.assertEquals(updatedPost.getTitle(), response.jsonPath().getString("title"), "Updated title does not match");
	    }

	    @Test
	    public void testPatchUpdatePost() {
	        int postId = 1;
	        Post updatedPost = new Post();
	        updatedPost.setTitle("Patched Title");

	        Response response = given()
	                .contentType(ContentType.JSON)
	                .body(updatedPost)
	                .when()
	                .patch(ApiConstants.POSTS_ENDPOINT + "/" + postId)
	                .then()
	                .statusCode(200)
	                .extract().response();

	        Assertions.assertEquals(updatedPost.getTitle(), response.jsonPath().getString("title"), "Patched title does not match");
	    }

	    @Test
	    public void testDeletePost() {
	        int postId = 1;
	        Response response = given()
	                .when()
	                .delete(ApiConstants.POSTS_ENDPOINT + "/" + postId)
	                .then()
	                .statusCode(200)
	                .extract().response();

	        // JSONPlaceholder is a mock API and does not persist deletions.
	    }

	    @Test
	    public void testGetCommentsByPostId() {
	        int postId = 1;
	        Response response = given()
	                .when()
	                .get(ApiConstants.COMMENTS_ENDPOINT + "?postId=" + postId)
	                .then()
	                .statusCode(200)
	                .extract().response();

	        Assertions.assertTrue(response.jsonPath().getList("$").size() > 0, "No comments found for the postId");
	    }
}
