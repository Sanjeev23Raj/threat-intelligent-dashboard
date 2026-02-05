import React from 'react';
import SeverityPie from '../components/charts/SeverityPie';
import TrendLine from '../components/charts/TrendLine';
import VulnerabilityTable from '../components/table/VulnerabilityTable';

const Dashboard = () => {
    return (
        <div>
            <h2>Dashboard</h2>
            <div style={{ display: 'flex', gap: '2rem' }}>
                <div style={{ width: '300px' }}>
                    <SeverityPie />
                </div>
                <div style={{ width: '300px' }}>
                    <TrendLine />
                </div>
            </div>
            <div style={{ marginTop: '2rem' }}>
                <VulnerabilityTable />
            </div>
        </div>
    );
};

export default Dashboard;
