function executeDispatchesAndReleaseTopLevel(arg0) {
  let _dispatchInstances;
  let _dispatchListeners;
  const tmp = arg0;
  if (tmp) {
    ({ _dispatchListeners, _dispatchInstances } = arg0);
    if (closure_1_2(_dispatchListeners)) {
      if (0 < _dispatchListeners.length) {
        let num4 = 0;
        if (!arg0.isPropagationStopped()) {
          closure_1_39(arg0, _dispatchListeners[num4], _dispatchInstances[num4]);
          const sum = num4 + 1;
          while (sum < _dispatchListeners.length) {
            num4 = sum;
            if (arg0.isPropagationStopped()) {
              break;
            }
          }
        }
      }
    } else if (_dispatchListeners) {
      closure_1_39(arg0, _dispatchListeners, _dispatchInstances);
    }
    arg0._dispatchListeners = null;
    arg0._dispatchInstances = null;
    if (!arg0.isPersistent()) {
      const constructor = arg0.constructor;
      constructor.release(arg0);
    }
  }
}
