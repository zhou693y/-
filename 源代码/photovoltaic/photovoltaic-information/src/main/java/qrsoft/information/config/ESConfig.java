package qrsoft.information.config;

import org.apache.http.HttpHost;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestHighLevelClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * ES配置类
 */
@Configuration
public class ESConfig {

	@Bean
	public RestHighLevelClient restHighLevelClient() {
		return new RestHighLevelClient(RestClient.builder(
				new HttpHost("master", 9200, "http"),
				new HttpHost("slave1", 9200, "http"),
				new HttpHost("slave2", 9200, "http")));
	}
}
