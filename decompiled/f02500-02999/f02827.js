function getAll(arg0) {
  const _searchParams = this._searchParams;
  let value = _searchParams.get(arg0);
  if (value > null) {
    value = [];
  }
  return value;
}
