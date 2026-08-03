package be.odleift.yonderdesigner.minecraft;

import net.minecraft.world.level.biome.Climate;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;


public class ClimateParameterPoint {


    private final double temperatureMin;
    private final double temperatureMax;

    private final double humidityMin;
    private final double humidityMax;

    private final double continentalnessMin;
    private final double continentalnessMax;

    private final double erosionMin;
    private final double erosionMax;

    private final double depthMin;
    private final double depthMax;

    private final double weirdnessMin;
    private final double weirdnessMax;

    private final long offset;

    private final String biome;


    @JsonCreator
    public ClimateParameterPoint(

            @JsonProperty("temperatureMin") double temperatureMin,
            @JsonProperty("temperatureMax") double temperatureMax,

            @JsonProperty("humidityMin") double humidityMin,
            @JsonProperty("humidityMax") double humidityMax,

            @JsonProperty("continentalnessMin") double continentalnessMin,
            @JsonProperty("continentalnessMax") double continentalnessMax,

            @JsonProperty("erosionMin") double erosionMin,
            @JsonProperty("erosionMax") double erosionMax,

            @JsonProperty("depthMin") double depthMin,
            @JsonProperty("depthMax") double depthMax,

            @JsonProperty("weirdnessMin") double weirdnessMin,
            @JsonProperty("weirdnessMax") double weirdnessMax,

            @JsonProperty("offset") long offset,

            @JsonProperty("biome") String biome
    ) {

        this.temperatureMin = temperatureMin;
        this.temperatureMax = temperatureMax;

        this.humidityMin = humidityMin;
        this.humidityMax = humidityMax;

        this.continentalnessMin = continentalnessMin;
        this.continentalnessMax = continentalnessMax;

        this.erosionMin = erosionMin;
        this.erosionMax = erosionMax;

        this.depthMin = depthMin;
        this.depthMax = depthMax;

        this.weirdnessMin = weirdnessMin;
        this.weirdnessMax = weirdnessMax;

        this.offset = offset;

        this.biome = biome;

    }

    public double getTemperatureMin() {return temperatureMin;}
    public double getTemperatureMax() {return temperatureMax;}
    public double getHumidityMin() {return humidityMin;}
    public double getHumidityMax() {return humidityMax;}
    public double getContinentalnessMin() {return continentalnessMin;}
    public double getContinentalnessMax() {return continentalnessMax;}
    public double getErosionMin() {return erosionMin;}
    public double getErosionMax() {return erosionMax;}
    public double getDepthMin() {return depthMin;}
    public double getDepthMax() {return depthMax;}
    public double getWeirdnessMin() {return weirdnessMin;}
    public double getWeirdnessMax() {return weirdnessMax;}
    public long getOffset() {return offset;}
    public String getBiome() {return biome;}

    public Climate.ParameterPoint toParameterPoint() {
        return Climate.parameters(
                Climate.Parameter.span((float) temperatureMin, (float) temperatureMax),
                Climate.Parameter.span((float) humidityMin, (float) humidityMax),
                Climate.Parameter.span((float) continentalnessMin, (float) continentalnessMax),
                Climate.Parameter.span((float) erosionMin, (float) erosionMax),
                Climate.Parameter.span((float) depthMin, (float) depthMax),
                Climate.Parameter.span((float) weirdnessMin, (float) weirdnessMax),
                offset
        );

    }

}

