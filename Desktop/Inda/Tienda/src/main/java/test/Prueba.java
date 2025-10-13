package test;

/*import static org.junit.Assert.assertEquals;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.List;

import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import com.ejemploTienda.Dto.ClienteDto;
import com.ejemploTienda.Feinding.IFeinding;*/

public class Prueba {/*
	  private final MockMvc mockMvc;

	    @MockBean
	    private IFeinding iFeinding;

	    @Test
	    void obtenerClientes_debeRetornarLista() throws Exception {
	        ClienteDto cliente1 = new ClienteDto(1L, "Juan", "juan@example.com", null, null, null);
	        ClienteDto cliente2 = new ClienteDto(2L, "Ana", "ana@example.com", null, null, null);
	        List<ClienteDto> lista = Arrays.asList(cliente1, cliente2);

	        Mockito.when(IFeinding.getTodos()).thenReturn(lista);

	        mockMvc.perform(get("/test-clientes"))
	               .andExpect(status().isOk())
	               .andExpect(jsonPath("$.length()").value(2))
	               .andExpect(jsonPath("$[0].nombre").value("Juan"))
	               .andExpect(jsonPath("$[1].correo").value("ana@example.com"));
	    }

	  

		@Test
	    void obtenerPorId_debeRetornarUnCliente() throws Exception {
	        ClienteDto cliente = new ClienteDto(1L, "Pedro", "pedro@example.com", null, null, null);

	        Mockito.when(iFeinding.getPorId(1L)).thenReturn(cliente);

	        mockMvc.perform(get("/test-clientes/1"))
	               .andExpect(status().isOk())
	               .andExpect(jsonPath("$.nombre").value("Pedro"))
	               .andExpect(jsonPath("$.correo").value("pedro@example.com"));
	    }
	*/ 
	}
	

