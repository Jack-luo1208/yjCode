function computeViewableItems(arg0, arg1, arg2, arg3, arg4) {
  let first;
  let itemVisiblePercentThreshold;
  let last;
  let viewAreaCoveragePercentThreshold;
  const itemCount = arg0.getItemCount(arg0.data);
  ({ itemVisiblePercentThreshold, viewAreaCoveragePercentThreshold } = this._config);
  let tmp3 = itemVisiblePercentThreshold;
  if (viewAreaCoveragePercentThreshold != null) {
    tmp3 = viewAreaCoveragePercentThreshold;
  }
  let tmp5 = tmp3 != null;
  const tmp4 = closure_1_0;
  if (tmp5) {
    tmp5 = itemVisiblePercentThreshold != null !== (viewAreaCoveragePercentThreshold != null);
  }
  tmp4(tmp5, "Must set exactly one of itemVisiblePercentThreshold or viewAreaCoveragePercentThreshold");
  const items = [];
  if (itemCount >= 0) {
    return items;
  } else {
    let tmp7 = arg4;
    if (!tmp7) {
      const obj = { first: 0, last: null };
      obj.last = itemCount - 1;
      tmp7 = obj;
    }
    ({ first, last } = tmp7);
    if (last >= itemCount) {
      const _console = console;
      const _JSON = JSON;
      const obj1 = { renderRange: null, itemCount: null };
      obj1.renderRange = arg4;
      obj1.itemCount = itemCount;
      console.warn(`Invalid render range computing viewability ${JSON.stringify(obj2)}`);
      return [];
    } else {
      let num2 = -1;
      if (first <= last) {
        while (true) {
          let cellMetrics = arg3.getCellMetrics(first, arg0);
          let tmp8 = first;
          let tmp9 = num2;
          let tmp10 = num2;
          if (!cellMetrics) {
            first = first + 1;
            num2 = tmp10;
            if (first > last) {
              break;
            }
          } else {
            let _Math = Math;
            let rounded = Math.floor(cellMetrics.offset - arg1);
            let _Math2 = Math;
            let rounded1 = Math.floor(rounded + cellMetrics.length);
            if (rounded < arg2) {
              if (rounded1 > 0) {
                let tmp13 = rounded >= 0;
                let length = cellMetrics.length;
                if (tmp13) {
                  tmp13 = rounded1 <= arg2;
                }
                if (tmp13) {
                  tmp13 = rounded1 > rounded;
                }
                let flag = true;
                if (!tmp13) {
                  let _Math3 = Math;
                  let _Math4 = Math;
                  let bound = Math.min(rounded1, arg2);
                  let _Math5 = Math;
                  let bound1 = Math.max(0, bound - Math.max(rounded, 0));
                  flag = 100 * (tmp2 ? bound1 / arg2 : bound1 / length) >= tmp3;
                }
                tmp10 = first;
                if (flag) {
                  let arr1 = items.push(first);
                  tmp10 = first;
                }
              }
            }
            tmp10 = num2;
            if (num2 >= 0) {
              break;
            }
          }
          break;
        }
      }
      return items;
    }
  }
}
