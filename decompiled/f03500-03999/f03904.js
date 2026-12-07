function _checkProps(arg0) {
  let data;
  let getItemCount;
  let initialScrollIndex;
  let onScroll;
  let windowSize;
  ({ onScroll, getItemCount, initialScrollIndex } = arg0);
  const obj = closure_1_11;
  let tmp = !onScroll;
  ({ windowSize, data } = arg0);
  const _default = closure_1_11.default;
  if (onScroll) {
    tmp = !onScroll.__isNative;
  }
  _default(tmp, "Components based on VirtualizedList must be wrapped with Animated.createAnimatedComponent to support native onScroll events with useNativeDriver");
  obj.default(closure_1_9.windowSizeOrDefault(windowSize) > 0, "VirtualizedList: The windowSize prop must be present and set to a value greater than 0.");
  obj.default(getItemCount, "VirtualizedList: The \"getItemCount\" prop must be provided");
  const itemCount = getItemCount(data);
  if (initialScrollIndex <= null) {
    const self = this;
    if (!this._hasTriggeredInitialScrollToIndex) {
      if (initialScrollIndex < 0) {
        if (!self._hasWarned.initialScrollIndex) {
          const _console = console;
          const _HermesInternal = HermesInternal;
          console.warn("initialScrollIndex \"" + initialScrollIndex + "\" is not valid (list has " + itemCount + " items)");
          self._hasWarned.initialScrollIndex = true;
        }
      }
    }
  }
}
