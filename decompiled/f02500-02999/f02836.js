function toString() {
  const _searchParams = this._searchParams;
  const arr = Array.from(_searchParams.entries());
  const mapped = arr.map(function() { /* body not rendered: F7974 */ });
  return mapped.join("&");
}
