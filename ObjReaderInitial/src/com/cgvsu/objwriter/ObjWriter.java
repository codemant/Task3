package com.cgvsu.objwriter;

import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;
import com.cgvsu.math.Vector2f;
import com.cgvsu.math.Vector3f;

public class ObjWriter {

    public static String write(Model model) {
        StringBuilder sb = new StringBuilder();

        // Вершины
        if (model.vertices != null) {
            for (Vector3f v : model.vertices) {
                sb.append("v ").append(v.x).append(" ").append(v.y).append(" ").append(v.z).append("\n");
            }
        }

        // Текстурные вершины
        if (model.textureVertices != null) {
            for (Vector2f vt : model.textureVertices) {
                sb.append("vt ").append(vt.x).append(" ").append(vt.y).append("\n");
            }
        }

        // Нормали
        if (model.normals != null) {
            for (Vector3f vn : model.normals) {
                sb.append("vn ").append(vn.x).append(" ").append(vn.y).append(" ").append(vn.z).append("\n");
            }
        }

        // Полигоны
        if (model.polygons != null) {
            for (Polygon polygon : model.polygons) {
                sb.append("f");

                int vertexCount = polygon.getVertexIndices().size();

                boolean hasTexture = !polygon.getTextureVertexIndices().isEmpty();
                boolean hasNormal = !polygon.getNormalIndices().isEmpty();

                for (int i = 0; i < vertexCount; i++) {
                    sb.append(" ");

                    int v = polygon.getVertexIndices().get(i) + 1;

                    sb.append(v);

                    if (hasTexture && hasNormal) {
                        sb.append("/").append(polygon.getTextureVertexIndices().get(i) + 1).append("/").append(polygon.getNormalIndices().get(i) + 1);
                    } else if (hasTexture) {
                        sb.append("/").append(polygon.getTextureVertexIndices().get(i) + 1);
                    } else if (hasNormal) {
                        sb.append("//").append(polygon.getNormalIndices().get(i) + 1);
                    }
                }

                sb.append("\n");
            }
        }

        return sb.toString();
    }
}
