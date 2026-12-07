function emit(arg0) {
  const _eventEmitter = this._eventEmitter;
  const emit = _eventEmitter.emit;
  const items = [];
  items[0] = arg0;
  HermesBuiltin.applyArguments(HermesBuiltin.apply(1), 1);
  HermesBuiltin.applyWithNewTarget(items, _eventEmitter);
}
