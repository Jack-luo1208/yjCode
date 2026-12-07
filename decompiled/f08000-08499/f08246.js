function _getNonViewportRenderRegions(arg0) {
  const tmp = closure_1_0;
  if (closure_1_0._lastFocusedCellKey) {
    if (tmp._cellRefs[tmp._lastFocusedCellKey]) {
      const index = tmp._cellRefs[tmp._lastFocusedCellKey].props.index;
      const itemCount = arg0.getItemCount(arg0.data);
      if (index < itemCount) {
        if (closure_2_23._getItemKey(arg0, index) >= tmp._lastFocusedCellKey) {
          let diff = index - 1;
          let tmp5 = index;
          let tmp6 = tmp;
          if (0 <= diff) {
            let num = 0;
            let tmp4 = index;
            tmp5 = index;
            tmp6 = tmp;
            if (0 < tmp._scrollMetrics.visibleLength) {
              const diff1 = tmp4 - 1;
              const tmp8 = closure_1_0;
              const _listMetrics = closure_1_0._listMetrics;
              const sum = num + _listMetrics.getCellMetricsApprox(diff, arg0).length;
              const diff2 = diff - 1;
              tmp5 = diff1;
              tmp6 = closure_1_0;
              while (0 <= diff2) {
                diff = diff2;
                tmp4 = diff1;
                tmp5 = diff1;
                tmp6 = tmp8;
                num = sum;
                if (sum >= tmp8._scrollMetrics.visibleLength) {
                  break;
                }
              }
            }
          }
          let sum1 = index + 1;
          let tmp13 = index;
          if (sum1 < itemCount) {
            let num2 = 0;
            let tmp14 = index;
            tmp13 = index;
            if (0 < tmp6._scrollMetrics.visibleLength) {
              const sum2 = tmp14 + 1;
              const _listMetrics2 = closure_1_0._listMetrics;
              const sum3 = num2 + _listMetrics2.getCellMetricsApprox(sum1, arg0).length;
              const sum4 = sum1 + 1;
              tmp13 = sum2;
              const tmp16 = closure_1_0;
              while (sum4 < itemCount) {
                sum1 = sum4;
                tmp14 = sum2;
                tmp13 = sum2;
                num2 = sum3;
                if (sum3 >= tmp16._scrollMetrics.visibleLength) {
                  break;
                }
              }
            }
          }
          const obj = { first: null, last: null };
          obj.first = tmp5;
          obj.last = tmp13;
          const items = [];
          items[0] = obj;
          return items;
        }
      }
      return [];
    }
  }
  return [];
}
