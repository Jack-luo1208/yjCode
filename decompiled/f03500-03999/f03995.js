function ViewabilityHelper() {
  const merged = Object.assign({ _hasInteracted: false, _timers: null, _viewableIndices: null, _viewableItems: null });
  merged[1] = new Set();
  merged[2] = [];
  const set = new Set();
  merged[3] = new Map();
  let obj = arg0;
  const map = new Map();
  if (arg0 >= undefined) {
    obj = { viewAreaCoveragePercentThreshold: 0 };
  }
  merged._config = obj;
  return merged;
}
