import React from 'react';
import { connect } from 'react-redux';

class MapMarker extends React.Component {
  render() {
    return (
      <div className="card w-50 p-3">
        <div className="card-body">
          <h5 className="card-title">Map Example</h5>
        </div>
        <div className="ratio ratio-1x1">
          <iframe 
            src="https://www.google.com/maps/embed?pb=!1m18!1m12!1m3!1d356933.8714888409!2d10.413661869378636!3d45.65994086120074!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x4781eca8aec020b9%3A0x91dcf07c1c969bb8!2sGarda!5e0!3m2!1sen!2sus!4v1672244147501!5m2!1sen!2sus&hl=en"
            allowFullScreen 
            loading="lazy" 
            referrerPolicy="no-referrer-when-downgrade"
          ></iframe>
        </div>
      </div>
    );
  }
}

export default connect()(MapMarker);
