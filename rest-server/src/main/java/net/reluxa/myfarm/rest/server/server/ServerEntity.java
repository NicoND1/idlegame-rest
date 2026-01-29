package net.reluxa.myfarm.rest.server.server;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ServerEntity implements Server {
    private UUID id;
    private String name;
    private int size;
}
