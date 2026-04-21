package net.raphimc.minecraftauth.extra.realms.request;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.List;
import net.lenni0451.commons.gson.elements.GsonElement;
import net.lenni0451.commons.gson.elements.GsonObject;
import net.lenni0451.commons.httpclient.HttpResponse;
import net.lenni0451.commons.httpclient.requests.impl.GetRequest;
import net.raphimc.minecraftauth.extra.realms.model.RealmsServer;
import net.raphimc.minecraftauth.extra.realms.responsehandler.RealmsResponseHandler;

public class RealmsWorldsRequest
extends GetRequest
implements RealmsResponseHandler<List<RealmsServer>> {
    public RealmsWorldsRequest(String host) throws MalformedURLException {
        super("https://" + host + "/worlds");
    }

    @Override
    public List<RealmsServer> handle(HttpResponse response, GsonObject json) throws IOException {
        ArrayList<RealmsServer> servers = new ArrayList<RealmsServer>();
        for (GsonElement server : json.reqArray("servers")) {
            servers.add(RealmsServer.fromApiJson(server.asObject()));
        }
        return servers;
    }
}
