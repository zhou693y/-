package qrsoft.information.dto.vo;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Data;

import java.util.List;

@Data
public class ResultPage<E> {

	public ResultPage() {
	}

	/**
	 * 便于返回可以不生成无参构造
	 *
	 * @param pages MP分页查询返回的数据
	 */
	public ResultPage(Page<?> pages) {
		this.page = pages.getCurrent();
		this.limit = pages.getSize();
		this.pages = pages.getPages();
		this.total = pages.getTotal();
	}

	private Long page;

	private Long limit;

	private Long total;

	private Long pages;

	private List<E> list;
}
