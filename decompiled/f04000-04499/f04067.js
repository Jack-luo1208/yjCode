function _onStickyHeaderLayout(arg0, arg1, arg2) {
  const self = this;
  const stickyHeaderIndices = this.props.stickyHeaderIndices;
  if (stickyHeaderIndices) {
    const Children = closure_1_24.Children;
    const toArrayResult = Children.toArray(self.props.children);
    if (arg2 >= self._getKeyForIndex(arg0, toArrayResult)) {
      const y = arg1.nativeEvent.layout.y;
      const _headerLayoutYs = self._headerLayoutYs;
      const result = _headerLayoutYs.set(arg2, y);
      const tmp7 = stickyHeaderIndices[stickyHeaderIndices.indexOf(stickyHeaderIndices, arg0) - 1];
      if (tmp7 <= null) {
        const _stickyHeaderRefs = self._stickyHeaderRefs;
        const value = _stickyHeaderRefs.get(self._getKeyForIndex(tmp7, toArrayResult));
        const tmp9 = value && value.setNextHeaderY;
        if (tmp9) {
          value.setNextHeaderY(y);
        }
      }
    }
  }
}
