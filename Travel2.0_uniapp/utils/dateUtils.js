/**
 * 获取自然周编号（ISO 周标准：从周一算起）
 */
function getWeekNumber(date) {
	const target = new Date(date.valueOf());
	const dayNumber = target.getDay() || 7; // 周日是 0 → 当作 7
	target.setDate(target.getDate() + (4 - dayNumber)); // 转换到本周四
	const yearStart = new Date(target.getFullYear(), 0, 1);
	return Math.ceil((((target - yearStart) / 86400000) + 1) / 7);
}

/**
 * 获取中文星期几
 */
function getChineseDay(day) {
	const days = ['周日', '周一', '周二', '周三', '周四', '周五', '周六'];
	return days[day % 7];
}

/**
 * 按月份分组，再在每月内按自然周分组
 */
export function groupByWeek(dateArray) {
	// ✅ 先排序
	const sortedDates = [...dateArray].sort((a, b) => new Date(a) - new Date(b));

	const result = [];
	let currentMonthGroup = null; // 当前处理的月份组
	let currentWeek = [];
	let currentWeekNumber = null;

	sortedDates.forEach((dateStr) => {
		const date = new Date(dateStr);
		const month = date.getMonth(); // 0-11
		const year = date.getFullYear();
		const weekNumber = getWeekNumber(date);

		// 创建唯一标识的月份键（如 "2025-7"），注意这里要加 1
		const monthKey = `${year}-${month + 1}`;

		// --- 第一层：判断是否进入新月份 ---
		if (!currentMonthGroup || currentMonthGroup.monthKey !== monthKey) {
			// 推出上一周（如果存在）
			if (currentWeek.length > 0) {
				currentMonthGroup.weeks.push({
					week: currentMonthGroup.weeks.length + 1,
					startDate: currentWeek[0].date,
					endDate: currentWeek[currentWeek.length - 1].date,
					days: [...currentWeek],
				});
			}

			// 开启新月份
			if (currentMonthGroup) {
				result.push(currentMonthGroup);
			}

			currentMonthGroup = {
				year,
				month: month + 1, // 转为 1-12
				monthKey,
				weeks: []
			};

			// 重置周状态
			currentWeek = [];
			currentWeekNumber = null;
		}

		// --- 第二层：在当前月份内判断是否进入新周 ---
		if (currentWeekNumber !== weekNumber) {
			// 推出上一周
			if (currentWeek.length > 0) {
				currentMonthGroup.weeks.push({
					week: currentMonthGroup.weeks.length + 1,
					startDate: currentWeek[0].date,
					endDate: currentWeek[currentWeek.length - 1].date,
					days: [...currentWeek],
					isAdd: false
				});
			}
			currentWeek = [];
			currentWeekNumber = weekNumber;
		}

		// 添加当前日期
		currentWeek.push({
			date: dateStr,
			day: getChineseDay(date.getDay()),
			dayNumber: date.getDay(),
			month: date.getMonth(),
		});
	});

	// --- 收尾：处理最后一周和最后一个月 ---
	if (currentWeek.length > 0 && currentMonthGroup) {
		currentMonthGroup.weeks.push({
			week: currentMonthGroup.weeks.length + 1,
			startDate: currentWeek[0].date,
			endDate: currentWeek[currentWeek.length - 1].date,
			days: [...currentWeek],
			isAdd: false
		});
	}

	if (currentMonthGroup) {
		result.push(currentMonthGroup);
	}

	return result;
}