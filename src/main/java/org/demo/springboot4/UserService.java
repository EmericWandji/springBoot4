package org.demo.springboot4;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@NullMarked
public class UserService {
    // Liste non-null, mais éléments peuvent être null
    public List<@Nullable String> getResponses() {
        List<@Nullable String> responses = new ArrayList<>();
        responses.add("Excellent");
        responses.add(null);
        responses.add("Bon");
        return null;
    }
}
