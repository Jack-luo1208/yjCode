function scrollToOffset(arg0) {
  const self = this;
  const _scrollRef = this._scrollRef;
  if (_scrollRef <= null) {
    if (_scrollRef.scrollTo > null) {
      const _console2 = console;
      console.warn("No scrollTo method provided. This may be because you have two nested VirtualizedLists with the same orientation, or because you are using a custom component that does not implement scrollTo.");
    } else {
      const _orientationResult = self._orientation();
      if (_orientationResult.horizontal) {
        if (_orientationResult.rtl) {
          const _listMetrics = self._listMetrics;
          if (!_listMetrics.hasContentLength()) {
            const _console = console;
            console.warn("scrollToOffset may not be called in RTL before content is laid out");
          }
        }
      }
      const obj = { animated: null };
      obj.animated = tmp2;
      const scrollTo = _scrollRef.scrollTo;
      HermesBuiltin.arraySpread(obj, self._scrollToParamsFromOffset(tmp3));
      scrollTo(obj);
    }
  }
}
