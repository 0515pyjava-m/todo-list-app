package validation;

public class TaskValidation {

	public boolean validateTitle(String title) {
		// タイトルがnullまたは空でないことを確認
		if (title == null || title.trim().isEmpty()) {
			return false;
		}
		// ここに追加のビジネスロジック（例：文字数制限）を記述できます
		return true;
	}

	public boolean validateStatus(String status) {
		// ステータスが "true" または "false" であることを確認
		if (status == null) {
			return false;
		}
		return status.equals("true") || status.equals("false");
	}
}