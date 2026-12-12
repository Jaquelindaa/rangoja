package br.udesc.ceavi.ppr.projeto.legado;

/**
 * Serviço LEGADO de rastreamento de entregadores (fornecido pelo professor; NÃO pode ser alterado).
 * Usado na Entrega 2 do projeto RangoJá para aplicar o padrão Adapter.
 * Repare que a interface é "estranha" para o restante do sistema:
 * - o entregador é identificado por um código numérico (long);
 * - a posição volta como texto "LAT;LON" com vírgula decimal (ex.: "-27,0566;-49,5177");
 * - a distância é em METROS e o tempo estimado em SEGUNDOS.
 */

public class GeoTrackLegacyApi {
    public String obterPosicaoBruta(long codigoEntregador) {
        // Simulação: posição fixa próxima ao centro de Ibirama/SC
        return "-27,0566;-49,5177";
    }

    public int calcularDistanciaMetros(String origemBruta, String destinoBruta) {
        double[] o = parse(origemBruta);
        double[] d = parse(destinoBruta);
        double dLat = (d[0] - o[0]) * 111_320;
        double dLon = (d[1] - o[1]) * 111_320 * Math.cos(Math.toRadians(o[0]));
        return (int) Math.round(Math.sqrt(dLat * dLat + dLon * dLon));
    }

    public int estimarSegundos(int distanciaMetros) {
        return (int) Math.round(distanciaMetros / 6.0) + 120; // ~21,6 km/h + 2 min de retirada
    }

    private static double[] parse(String bruta) {
        String[] partes = bruta.split(";");
        return new double[]{
                Double.parseDouble(partes[0].replace(',', '.')),
                Double.parseDouble(partes[1].replace(',', '.'))
        };
    }
}