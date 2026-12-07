function RefreshControl() {
  const merged = Object.assign(this, new.target);
  closure_129_0 = merged;
  merged._lastNativeRefreshing = false;
  merged._onRefresh = function _onRefresh() { /* body not rendered: F8426 */ };
  merged._setNativeRef = function _setNativeRef() { /* body not rendered: F8427 */ };
  return merged;
}
