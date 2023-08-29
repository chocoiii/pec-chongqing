package com.pec.web.controller.tool;

import com.pec.PecApplication;
import com.pec.web.core.config.SwaggerConfig;
import io.github.swagger2markup.GroupBy;
import io.github.swagger2markup.Language;
import io.github.swagger2markup.Swagger2MarkupConfig;
import io.github.swagger2markup.Swagger2MarkupConverter;
import io.github.swagger2markup.builder.Swagger2MarkupConfigBuilder;
import io.github.swagger2markup.markup.builder.MarkupLanguage;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Paths;

@RunWith(SpringRunner.class)
@SpringBootTest
public class SwaggerUtils {
    private static final String url = "http://localhost:8080/v2/api-docs";

    /**

     * 生成AsciiDocs格式文档

     * @throws MalformedURLException

     */
    @Test
    public void generateAsciiDocs() throws MalformedURLException {

        /*Swagger2MarkupConfig config = new Swagger2MarkupConfigBuilder()
                .withMarkupLanguage(MarkupLanguage.ASCIIDOC)
                .build();

        Swagger2MarkupConverter.from(new URL("http://localhost:8080/v2/api-docs"))
                .withConfig(config)
                .build()
                .toFolder(Paths.get("src/docs/asciidoc/generated"));*/

        Swagger2MarkupConfig config = new Swagger2MarkupConfigBuilder()

                .withMarkupLanguage(MarkupLanguage.ASCIIDOC)

                .withOutputLanguage(Language.ZH)

                .withPathsGroupedBy(GroupBy.TAGS)

                .withGeneratedExamples()

                .withoutInlineSchema().build();


        Swagger2MarkupConverter.from(new URL(url))

                .withConfig(config)

                .build()

                .toFolder(Paths.get("./docs/asciidoc/generated"));

    }

    /**

     * 生成AsciiDocs格式文档,并汇总成一个文件

     * @throws MalformedURLException

     */

    public static void generateAsciiDocsToFile() throws MalformedURLException {

        Swagger2MarkupConfig config = new Swagger2MarkupConfigBuilder()

                .withMarkupLanguage(MarkupLanguage.ASCIIDOC)

                .withOutputLanguage(Language.ZH)

                .withPathsGroupedBy(GroupBy.TAGS)

                .withGeneratedExamples()

                .withoutInlineSchema()

                .build();


        Swagger2MarkupConverter.from(new URL(url))

                .withConfig(config)

                .build()

                .toFile(Paths.get("./docs/asciidoc/generated/all"));

    }


    /**

     * 生成Markdown格式文档

     * @throws MalformedURLException

     */

    public static void generateMarkdownDocs() throws MalformedURLException {

        Swagger2MarkupConfig config = new Swagger2MarkupConfigBuilder()

                .withMarkupLanguage(MarkupLanguage.MARKDOWN)

                .withOutputLanguage(Language.ZH)

                .withPathsGroupedBy(GroupBy.TAGS)

                .withGeneratedExamples()

                .withoutInlineSchema()

                .build();


        Swagger2MarkupConverter.from(new URL(url))

                .withConfig(config)

                .build()

                .toFolder(Paths.get("./docs/markdown/generated"));

    }

    /**

     * 生成Markdown格式文档,并汇总成一个文件

     * @throws MalformedURLException

     */

    public static void generateMarkdownDocsToFile() throws MalformedURLException {

        Swagger2MarkupConfig config = new Swagger2MarkupConfigBuilder()

                .withMarkupLanguage(MarkupLanguage.MARKDOWN)

                .withOutputLanguage(Language.ZH)

                .withPathsGroupedBy(GroupBy.TAGS)

                .withGeneratedExamples()

                .withoutInlineSchema()

                .build();


        Swagger2MarkupConverter.from(new URL(url))

                .withConfig(config)

                .build()

                .toFile(Paths.get("./docs/markdown/generated/all"));

    }


    /**

     * 生成Confluence格式文档

     * @throws MalformedURLException

     */

    public static void generateConfluenceDocs() throws MalformedURLException {

        Swagger2MarkupConfig config = new Swagger2MarkupConfigBuilder()

                .withMarkupLanguage(MarkupLanguage.CONFLUENCE_MARKUP)

                .withOutputLanguage(Language.ZH)

                .withPathsGroupedBy(GroupBy.TAGS)

                .withGeneratedExamples()

                .withoutInlineSchema()

                .build();


        Swagger2MarkupConverter.from(new URL(url))

                .withConfig(config)

                .build()

                .toFolder(Paths.get("./docs/confluence/generated"));

    }


    /**

     * 生成Confluence格式文档,并汇总成一个文件

     * @throws MalformedURLException

     */

    public static void generateConfluenceDocsToFile() throws MalformedURLException {

        Swagger2MarkupConfig config = new Swagger2MarkupConfigBuilder()

                .withMarkupLanguage(MarkupLanguage.CONFLUENCE_MARKUP)

                .withOutputLanguage(Language.ZH)

                .withPathsGroupedBy(GroupBy.TAGS)

                .withGeneratedExamples()

                .withoutInlineSchema()

                .build();


        Swagger2MarkupConverter.from(new URL(url))

                .withConfig(config)

                .build()

                .toFile(Paths.get("./docs/confluence/generated/all"));

    }
}
