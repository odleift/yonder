package be.odleift.yonder.client.climate;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class YonderBiomeWrangler {

    private static final double MAX_PENALTY = 0.99;

    private YonderBiomeWrangler() {
    }

    public static List<YonderBiomeCandidate> getCandidates(
            double latitude
    ) {

        List<YonderBiomeCandidate> candidates =
                new ArrayList<>();

        for (YonderBiomeProfile profile : YonderBiomeRegistry.BIOMES) {
            double penalty = profile.latitudePenalty(latitude);
            if (penalty >= MAX_PENALTY)
                continue;
            candidates.add(new YonderBiomeCandidate(profile, penalty));
        }

       // candidates.sort(Comparator.comparingDouble(YonderBiomeCandidate::penalty));

        return candidates;
    }

}