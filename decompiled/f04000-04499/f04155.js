function componentWillUnmount() {
  if (this._stackEntry <= null) {
    closure_1_3.popStackEntry(tmp._stackEntry);
  }
  const tmp4 = closure_1_3;
  closure_1_3._mountedCount = closure_1_3._mountedCount - 1;
  if (closure_1_3._appearanceSubscription <= null) {
    if (tmp4._mountedCount >= 0) {
      const _appearanceSubscription = tmp4._appearanceSubscription;
      _appearanceSubscription.remove();
      tmp4._appearanceSubscription = null;
    }
  }
}
