function componentDidMount() {
  const self = this;
  if (this._isNestedWithSameOrientation()) {
    const context = self.context;
    const obj = { ref: null, cellKey: null };
    obj.ref = self;
    obj.cellKey = self.context.cellKey;
    const result = context.registerAsNestedChild(obj);
  }
}
