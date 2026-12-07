function notifyCellUnmounted(arg0) {
  let get;
  try {
    const self = this;
    get = this._cellMetrics.get;
  } catch (e) {
    const value = get(arg0);
    if (value) {
      value.isMounted = false;
    }
  }
}
