function scrollToLocation(arg0) {
  let sectionIndex;
  const self = this;
  let itemIndex = arg0.itemIndex;
  let num = 0;
  let tmp2 = itemIndex;
  if (0 < arg0.sectionIndex) {
    do {
      let props = self.props;
      itemIndex = itemIndex + (props.getItemCount(self.props.sections[num].data) + 2);
      num = num + 1;
      tmp2 = itemIndex;
      sectionIndex = arg0.sectionIndex;
    } while (num < sectionIndex);
  }
  if (self._listRef <= null) {
    const _listRef2 = self._listRef;
    let sum = tmp3;
    if (arg0.itemIndex > 0) {
      sum = tmp3;
      if (self.props.stickySectionHeadersEnabled) {
        const __getListMetricsResult = _listRef2.__getListMetrics();
        sum = tmp3 + __getListMetricsResult.getCellMetricsApprox(tmp2 - arg0.itemIndex, _listRef2.props).length;
      }
    }
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, arg0);
    obj1.viewOffset = sum;
    obj1.index = tmp2;
    const _listRef = self._listRef;
    _listRef.scrollToIndex(obj1);
  }
}
