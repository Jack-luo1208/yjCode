function track(arg0) {
  this.stopTracking();
  this._tracking = arg0;
  if (this._tracking) {
    const _tracking = this._tracking;
    _tracking.update();
  }
}
