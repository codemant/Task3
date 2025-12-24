package com.cgvsu.objreader;

import com.cgvsu.math.Vector2f;
import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;
import com.cgvsu.objwriter.ObjWriter;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ObjWriterTest {
    @Test
    public void EmptyModel() {
        Model model = new Model();
        String result = ObjWriter.write(model);

        assertEquals("", result);
    }
    @Test
    public void AllSections() {
        Model model = new Model();

        model.vertices.add(new Vector3f(0.0f, 0.0f, 0.0f));
        model.vertices.add(new Vector3f(1.0f, 0.0f, 0.0f));

        model.textureVertices.add(new Vector2f(0.0f, 0.0f));
        model.textureVertices.add(new Vector2f(1.0f, 0.0f));

        model.normals.add(new Vector3f(0.0f, 0.0f, 1.0f));

        String result = ObjWriter.write(model);
        String expected = "v 0.0 0.0 0.0\n" + "v 1.0 0.0 0.0\n" + "vt 0.0 0.0\n" + "vt 1.0 0.0\n" + "vn 0.0 0.0 1.0\n";

        assertEquals(expected, result);
    }
    @Test
    public void PolygonVertexOnly() {
        Model model = new Model();

        model.vertices.add(new Vector3f(0.0f, 0.0f, 0.0f));
        model.vertices.add(new Vector3f(1.0f, 0.0f, 0.0f));
        model.vertices.add(new Vector3f(0.0f, 1.0f, 0.0f));

        Polygon polygon = new Polygon();
        polygon.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        model.polygons.add(polygon);

        String result = ObjWriter.write(model);
        String expected = "v 0.0 0.0 0.0\n" + "v 1.0 0.0 0.0\n" + "v 0.0 1.0 0.0\n" + "f 1 2 3\n";

        assertEquals(expected, result);
    }

    @Test
    public void PolygonWithTexture() {
        Model model = new Model();

        model.vertices.add(new Vector3f(0.0f, 0.0f, 0.0f));
        model.vertices.add(new Vector3f(1.0f, 0.0f, 0.0f));
        model.vertices.add(new Vector3f(0.0f, 1.0f, 0.0f));

        model.textureVertices.add(new Vector2f(0.0f, 0.0f));
        model.textureVertices.add(new Vector2f(1.0f, 0.0f));
        model.textureVertices.add(new Vector2f(0.0f, 1.0f));

        Polygon polygon = new Polygon();
        polygon.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        polygon.setTextureVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        model.polygons.add(polygon);

        String result = ObjWriter.write(model);
        String expected = "v 0.0 0.0 0.0\n" + "v 1.0 0.0 0.0\n" + "v 0.0 1.0 0.0\n" + "vt 0.0 0.0\n" + "vt 1.0 0.0\n" + "vt 0.0 1.0\n" + "f 1/1 2/2 3/3\n";

        assertEquals(expected, result);
    }

    @Test
    public void PolygonWithNormal() {
        Model model = new Model();

        model.vertices.add(new Vector3f(0.0f, 0.0f, 0.0f));
        model.vertices.add(new Vector3f(1.0f, 0.0f, 0.0f));
        model.vertices.add(new Vector3f(0.0f, 1.0f, 0.0f));

        model.normals.add(new Vector3f(0.0f, 0.0f, 1.0f));

        Polygon polygon = new Polygon();
        polygon.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        polygon.setNormalIndices(new ArrayList<>(Arrays.asList(0, 0, 0)));
        model.polygons.add(polygon);

        String result = ObjWriter.write(model);
        String expected = "v 0.0 0.0 0.0\n" + "v 1.0 0.0 0.0\n" + "v 0.0 1.0 0.0\n" + "vn 0.0 0.0 1.0\n" + "f 1//1 2//1 3//1\n";

        assertEquals(expected, result);
    }

    @Test
    public void PolygonWithAll() {
        Model model = new Model();

        model.vertices.add(new Vector3f(0.0f, 0.0f, 0.0f));
        model.vertices.add(new Vector3f(1.0f, 0.0f, 0.0f));
        model.vertices.add(new Vector3f(0.0f, 1.0f, 0.0f));

        model.textureVertices.add(new Vector2f(0.0f, 0.0f));
        model.textureVertices.add(new Vector2f(1.0f, 0.0f));
        model.textureVertices.add(new Vector2f(0.0f, 1.0f));

        model.normals.add(new Vector3f(0.0f, 0.0f, 1.0f));

        Polygon polygon = new Polygon();
        polygon.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        polygon.setTextureVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        polygon.setNormalIndices(new ArrayList<>(Arrays.asList(0, 0, 0)));
        model.polygons.add(polygon);

        String result = ObjWriter.write(model);
        String expected = "v 0.0 0.0 0.0\n" + "v 1.0 0.0 0.0\n" + "v 0.0 1.0 0.0\n" + "vt 0.0 0.0\n" + "vt 1.0 0.0\n" + "vt 0.0 1.0\n" + "vn 0.0 0.0 1.0\n" + "f 1/1/1 2/2/1 3/3/1\n";

        assertEquals(expected, result);
    }
}