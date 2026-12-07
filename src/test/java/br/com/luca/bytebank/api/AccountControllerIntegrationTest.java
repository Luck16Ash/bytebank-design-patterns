package br.com.luca.bytebank.api;
import br.com.luca.bytebank.ByteBankApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
@SpringBootTest(classes = ByteBankApplication.class)
@AutoConfigureMockMvc
class AccountControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;
    @Test
    void shouldCreateAccount() throws Exception {
        mockMvc.perform(
                        org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                                .post("/api/accounts")
                                .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                                .content("""
                            {
                                "owner": "Luca",
                                "openingBalance": 100.00
                            }
                            """)
                )
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isCreated())
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath("$.owner").value("Luca"))
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath("$.balance").value(100.00));
    }
    @Test
    void shouldFindAccountById() throws Exception {

        String response = mockMvc.perform(
                        org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                                .post("/api/accounts")
                                .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                                .content("""
                            {
                                "owner": "Maria",
                                "openingBalance": 200.00
                            }
                            """)
                )
                .andReturn()
                .getResponse()
                .getContentAsString();

        String id = com.jayway.jsonpath.JsonPath.read(response, "$.id");

        mockMvc.perform(
                        org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                                .get("/api/accounts/" + id)
                )
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isOk())
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath("$.owner").value("Maria"))
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath("$.balance").value(200.00));
    }
    @Test
    void shouldDepositAndWithdraw() throws Exception {

        String response = mockMvc.perform(
                        org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                                .post("/api/accounts")
                                .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                                .content("""
                            {
                                "owner": "Carlos",
                                "openingBalance": 100.00
                            }
                            """)
                )
                .andReturn()
                .getResponse()
                .getContentAsString();

        String id = com.jayway.jsonpath.JsonPath.read(response, "$.id");

        mockMvc.perform(
                        org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                                .post("/api/accounts/" + id + "/operations")
                                .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                                .content("""
                            {
                                "type": "DEPOSIT",
                                "amount": 50.00
                            }
                            """)
                )
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isOk());

        mockMvc.perform(
                        org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                                .post("/api/accounts/" + id + "/operations")
                                .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                                .content("""
                            {
                                "type": "WITHDRAW",
                                "amount": 30.00
                            }
                            """)
                )
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isOk())
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath("$.balance").value(120.00));
    }
    @Test
    void shouldReturnNotFoundWhenAccountDoesNotExist() throws Exception {

        String id = java.util.UUID.randomUUID().toString();

        mockMvc.perform(
                        org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                                .get("/api/accounts/" + id)
                )
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isNotFound())
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath("$.error").exists());
    }
    @Test
    void shouldRejectAccountWithoutOwner() throws Exception {

        mockMvc.perform(
                        org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                                .post("/api/accounts")
                                .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                                .content("""
                            {
                                "owner": "",
                                "openingBalance": 100.00
                            }
                            """)
                )
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isBadRequest());
    }
    @Test
    void shouldRejectWithdrawalWithInsufficientBalance() throws Exception {

        String response = mockMvc.perform(
                        org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                                .post("/api/accounts")
                                .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                                .content("""
                            {
                                "owner": "Carlos",
                                "openingBalance": 50.00
                            }
                            """)
                )
                .andReturn()
                .getResponse()
                .getContentAsString();

        String id = com.jayway.jsonpath.JsonPath.read(response, "$.id");

        mockMvc.perform(
                        org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                                .post("/api/accounts/" + id + "/operations")
                                .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                                .content("""
                            {
                                "type": "WITHDRAW",
                                "amount": 100.00
                            }
                            """)
                )
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isBadRequest())
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath("$.error").value("Saldo insuficiente"));
    }
}
