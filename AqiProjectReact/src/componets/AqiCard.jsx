import React, { useState } from 'react';

export default function AqiCard() {
  const [city, setCity] = useState('pune');
  const [data, setData] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  async function search() {
    setLoading(true);
    setError(null);
    setData(null);
    try {
      const res = await fetch(`http://localhost:8080/api/aqi/${encodeURIComponent(city)}`);
      if (!res.ok) throw new Error('Network response was not ok');
      const json = await res.json();
      setData(json);
    } catch (err) {
      setError(err.message || 'Failed to fetch');
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="max-w-md mx-auto p-4">
      <div className="flex gap-2 mb-4">
        <input
          className="flex-1 p-2 border rounded"
          value={city}
          onChange={(e) => setCity(e.target.value)}
        />
        <button
          onClick={search}
          className="px-4 py-2 rounded shadow bg-blue-600 text-white"
        >
          Search
        </button>
      </div>

      {loading && <div>Loading...</div>}
      {error && <div className="text-red-600">{error}</div>}

      {data && (
        <div className="p-4 rounded-lg shadow-lg bg-white">
          <div className="text-sm text-gray-500">{data.city}</div>
          <div className="flex items-baseline gap-4">
            <div className="text-4xl font-bold">{data.aqi}</div>
            <div className="text-sm">AQI</div>
            <div className="ml-auto text-sm text-gray-600">{data.dominantPollutant}</div>
          </div>

          <div className="mt-3 grid grid-cols-3 gap-2 text-sm">
            <div>
              <div className="text-gray-500">PM2.5</div>
              <div className="font-semibold">{data.pm25 ?? '-'}</div>
            </div>
            <div>
              <div className="text-gray-500">PM10</div>
              <div className="font-semibold">{data.pm10 ?? '-'}</div>
            </div>
            <div>
              <div className="text-gray-500">Temp</div>
              <div className="font-semibold">{data.temperature ?? '-'}°C</div>
            </div>
</div>


<div className="mt-3 text-xs text-gray-400">Observed: {data.timeObserved}</div>
</div>
)}
</div>
);
}