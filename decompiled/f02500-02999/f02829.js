function set(arg0, arg1) {
  const _searchParams = this._searchParams;
  const items = [];
  items[0] = arg1;
  const result = _searchParams.set(arg0, items);
}
