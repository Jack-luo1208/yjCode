function getEventHandlers() {
  const self = this;
  if (this._eventHandlers > null) {
    self._eventHandlers = self._createEventHandlers();
  }
  return self._eventHandlers;
}
