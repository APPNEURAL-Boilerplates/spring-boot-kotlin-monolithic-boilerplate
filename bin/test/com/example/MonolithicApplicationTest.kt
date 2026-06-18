package com.example

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.*

@SpringBootTest
@AutoConfigureMockMvc
class MonolithicApplicationTest {

    @Autowired
    lateinit var mockMvc: MockMvc

    @Test
    fun `test root endpoint`() {
        mockMvc.perform(get("/"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.ok").value(true))
            .andExpect(jsonPath("$.data.message").value("Spring Boot Kotlin Monolithic Boilerplate"))
    }

    @Test
    fun `test health endpoint`() {
        mockMvc.perform(get("/health"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.ok").value(true))
            .andExpect(jsonPath("$.data.status").value("UP"))
    }

    @Test
    fun `test create and get item`() {
        val createJson = """{"name":"Widget","description":"A useful widget","price":9.99}"""

        val result = mockMvc.perform(post("/api/v1/items")
            .contentType(MediaType.APPLICATION_JSON)
            .content(createJson))
            .andExpect(status().isCreated)
            .andExpect(jsonPath("$.ok").value(true))
            .andExpect(jsonPath("$.data.item.name").value("Widget"))
            .andReturn()

        val response = result.response.contentAsString
        val id = extractId(response)

        mockMvc.perform(get("/api/v1/items/$id"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.data.item.name").value("Widget"))
    }

    @Test
    fun `test update item`() {
        val createJson = """{"name":"Old","description":"Old desc","price":1.00}"""
        val result = mockMvc.perform(post("/api/v1/items")
            .contentType(MediaType.APPLICATION_JSON)
            .content(createJson))
            .andExpect(status().isCreated)
            .andReturn()

        val id = extractId(result.response.contentAsString)

        val updateJson = """{"name":"New"}"""
        mockMvc.perform(patch("/api/v1/items/$id")
            .contentType(MediaType.APPLICATION_JSON)
            .content(updateJson))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.data.item.name").value("New"))
            .andExpect(jsonPath("$.data.item.price").value(1.00))
    }

    @Test
    fun `test delete item`() {
        val createJson = """{"name":"ToDelete","description":"","price":0.00}"""
        val result = mockMvc.perform(post("/api/v1/items")
            .contentType(MediaType.APPLICATION_JSON)
            .content(createJson))
            .andExpect(status().isCreated)
            .andReturn()

        val id = extractId(result.response.contentAsString)

        mockMvc.perform(delete("/api/v1/items/$id"))
            .andExpect(status().isNoContent)

        mockMvc.perform(get("/api/v1/items/$id"))
            .andExpect(status().isNotFound)
    }

    @Test
    fun `test create and get user`() {
        val createJson = """{"name":"Alice","email":"alice@example.com"}"""

        val result = mockMvc.perform(post("/api/v1/users")
            .contentType(MediaType.APPLICATION_JSON)
            .content(createJson))
            .andExpect(status().isCreated)
            .andExpect(jsonPath("$.ok").value(true))
            .andExpect(jsonPath("$.data.user.name").value("Alice"))
            .andReturn()

        val id = extractUserId(result.response.contentAsString)

        mockMvc.perform(get("/api/v1/users/$id"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.data.user.email").value("alice@example.com"))
    }

    @Test
    fun `test list users`() {
        mockMvc.perform(get("/api/v1/users"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.ok").value(true))
            .andExpect(jsonPath("$.data.users").isArray)
    }

    private fun extractId(json: String): String {
        val regex = """"id":"([^"]+)"""".toRegex()
        return regex.find(json)!!.groupValues[1]
    }

    private fun extractUserId(json: String): String {
        val regex = """"id":"([^"]+)"""".toRegex()
        return regex.find(json)!!.groupValues[1]
    }
}
