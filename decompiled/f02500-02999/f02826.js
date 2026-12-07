function get(arg0) {
  const _searchParams = this._searchParams;
  const value = _searchParams.get(arg0);
  let first = null;
  if (value) {
    first = value[0];
  }
  return first;
}
