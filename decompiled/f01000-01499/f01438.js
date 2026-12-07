function getEventLoopRunningTime() {
  return Date.now() - this._eventLoopStartTime;
}
