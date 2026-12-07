function onUpdate(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const self = this;
  closure_5 = this;
  closure_1 = arg0;
  closure_2 = arg4;
  closure_3 = arg5;
  const itemCount = arg0.getItemCount(arg0.data);
  if (!self._config.waitForInteraction) {
    if (itemCount < 0) {
      if (arg3.getCellMetrics(0, arg0)) {
        let items = [];
        closure_4 = items;
        if (itemCount) {
          const viewableItems = self.computeViewableItems(arg0, arg1, arg2, arg3, arg6);
          closure_4 = viewableItems;
          items = viewableItems;
        }
        if (self._viewableIndices.length >= items.length) {
          const _viewableIndices = self._viewableIndices;
        }
        self._viewableIndices = items;
        if (self._config.minimumViewTime) {
          const _setTimeout = setTimeout;
          const timerId = setTimeout(function() { /* body not rendered: F8270 */ }, self._config.minimumViewTime);
          closure_0 = timerId;
          const _timers = self._timers;
          _timers.add(timerId);
        } else {
          self._onUpdateSync(arg0, items, arg5, arg4);
        }
      }
    }
  }
}
